package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MegaphoneCircle24: ImageVector
    get() {
        if (_MegaphoneCircle24 != null) {
            return _MegaphoneCircle24!!
        }
        _MegaphoneCircle24 = ImageVector.Builder(
            name = "MegaphoneCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, -20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, 20f)
                close()
                moveToRelative(-4f, -7.57f)
                lineToRelative(-0.86f, -0.31f)
                arcTo(1.75f, 1.75f, 0f, false, true, 6f, 12.46f)
                verticalLineToRelative(-0.95f)
                curveToRelative(0f, -0.73f, 0.45f, -1.38f, 1.14f, -1.64f)
                lineToRelative(7.5f, -2.77f)
                arcTo(1.75f, 1.75f, 0f, false, true, 17f, 8.75f)
                verticalLineToRelative(6.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.36f, 1.64f)
                lineToRelative(-1.43f, -0.53f)
                arcTo(2.63f, 2.63f, 0f, false, true, 8f, 15.88f)
                verticalLineToRelative(-1.45f)
                close()
                moveToRelative(3.75f, 1.4f)
                verticalLineToRelative(0.04f)
                arcToRelative(1.13f, 1.13f, 0f, false, true, -2.25f, 0f)
                verticalLineTo(15f)
                lineToRelative(2.25f, 0.83f)
                close()
            }
        }.build()
        return _MegaphoneCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneCircle24: ImageVector? = null
