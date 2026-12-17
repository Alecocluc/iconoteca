package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonPasskey16: ImageVector
    get() {
        if (_PersonPasskey16 != null) {
            return _PersonPasskey16!!
        }
        _PersonPasskey16 = ImageVector.Builder(
            name = "PersonPasskey16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 8f)
                horizontalLineToRelative(5.82f)
                curveToRelative(0.12f, 0.72f, 0.47f, 1.35f, 0.97f, 1.83f)
                verticalLineToRelative(3.22f)
                curveToRelative(-0.83f, 0.58f, -1.94f, 0.95f, -3.29f, 0.95f)
                curveToRelative(-3.14f, 0f, -5f, -2.03f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                curveTo(3f, 8.67f, 3.67f, 8f, 4.5f, 8f)
                close()
                moveTo(8f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 8f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(6.24f, 8.39f)
                arcTo(2.5f, 2.5f, 0f, true, false, 12f, 9.5f)
                verticalLineToRelative(3.86f)
                curveToRelative(0f, 0.09f, 0.03f, 0.18f, 0.1f, 0.24f)
                lineToRelative(1.16f, 1.24f)
                curveToRelative(0.14f, 0.15f, 0.37f, 0.15f, 0.51f, 0.01f)
                lineToRelative(1.17f, -1.13f)
                arcToRelative(0.36f, 0.36f, 0f, false, false, 0.03f, -0.47f)
                lineTo(14f, 12f)
                lineToRelative(0.9f, -0.77f)
                arcToRelative(0.36f, 0.36f, 0f, false, false, 0.04f, -0.5f)
                lineToRelative(-0.7f, -0.84f)
                close()
                moveToRelative(0.01f, -3.14f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _PersonPasskey16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPasskey16: ImageVector? = null
