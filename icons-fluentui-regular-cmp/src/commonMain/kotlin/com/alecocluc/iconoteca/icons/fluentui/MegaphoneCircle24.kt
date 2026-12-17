package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MegaphoneCircle24: ImageVector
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
                moveTo(3.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -17f, 0f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveToRelative(2.64f, 5.1f)
                arcTo(1.75f, 1.75f, 0f, false, true, 17f, 8.76f)
                verticalLineToRelative(6.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.36f, 1.64f)
                lineToRelative(-1.56f, -0.58f)
                arcTo(2.63f, 2.63f, 0f, false, true, 8f, 15.38f)
                verticalLineToRelative(-0.95f)
                lineToRelative(-0.86f, -0.31f)
                arcTo(1.75f, 1.75f, 0f, false, true, 6f, 12.46f)
                verticalLineToRelative(-0.95f)
                curveToRelative(0f, -0.73f, 0.45f, -1.38f, 1.14f, -1.64f)
                lineToRelative(7.5f, -2.77f)
                close()
                moveTo(9.5f, 15f)
                verticalLineToRelative(0.38f)
                arcToRelative(1.13f, 1.13f, 0f, false, false, 2.17f, 0.42f)
                lineTo(9.5f, 15f)
                close()
                moveToRelative(6f, -6.24f)
                curveToRelative(0f, -0.18f, -0.18f, -0.3f, -0.34f, -0.24f)
                lineToRelative(-7.5f, 2.78f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.16f, 0.23f)
                verticalLineToRelative(0.95f)
                curveToRelative(0f, 0.1f, 0.06f, 0.2f, 0.16f, 0.24f)
                lineToRelative(7.5f, 2.77f)
                curveToRelative(0.16f, 0.06f, 0.34f, -0.06f, 0.34f, -0.23f)
                verticalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _MegaphoneCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneCircle24: ImageVector? = null
