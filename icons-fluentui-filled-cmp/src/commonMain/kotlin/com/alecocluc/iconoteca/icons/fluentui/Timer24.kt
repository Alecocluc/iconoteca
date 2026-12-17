package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Timer24: ImageVector
    get() {
        if (_Timer24 != null) {
            return _Timer24!!
        }
        _Timer24 = ImageVector.Builder(
            name = "Timer24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 0f, 17f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 0f, -17f)
                close()
                moveToRelative(0f, 3f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.74f, 0.65f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineToRelative(4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(8.65f)
                arcTo(0.75f, 0.75f, 0f, false, false, 12f, 8f)
                close()
                moveToRelative(7.17f, -2.88f)
                lineToRelative(0.08f, 0.06f)
                lineToRelative(1.15f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.9f, 1.2f)
                lineToRelative(-0.08f, -0.06f)
                lineToRelative(-1.15f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.9f, -1.2f)
                close()
                moveTo(14.25f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(4.6f)
                close()
            }
        }.build()
        return _Timer24!!
    }

@Suppress("ObjectPropertyName")
private var _Timer24: ImageVector? = null
