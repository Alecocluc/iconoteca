package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Timer24: ImageVector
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
                moveToRelative(0f, 1.5f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveTo(12f, 8f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-4.6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(7.15f, -2.89f)
                lineToRelative(0.08f, 0.06f)
                lineToRelative(1.16f, 0.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.88f, 1.21f)
                lineToRelative(-0.08f, -0.06f)
                lineToRelative(-1.16f, -0.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.88f, -1.22f)
                close()
                moveToRelative(-4.9f, -2.61f)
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
