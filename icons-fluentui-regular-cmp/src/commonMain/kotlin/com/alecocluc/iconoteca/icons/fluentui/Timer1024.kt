package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Timer1024: ImageVector
    get() {
        if (_Timer1024 != null) {
            return _Timer1024!!
        }
        _Timer1024 = ImageVector.Builder(
            name = "Timer1024",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 8.38f, 7.05f)
                arcToRelative(4.28f, 4.28f, 0f, false, false, -1.52f, 0.04f)
                arcToRelative(7f, 7f, 0f, true, false, -6.36f, 8.4f)
                verticalLineToRelative(1.5f)
                lineTo(12f, 22f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 0f, -17f)
                close()
                moveToRelative(0.75f, 7.4f)
                verticalLineTo(8.66f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0.1f)
                verticalLineToRelative(4.59f)
                curveToRelative(0.21f, -0.34f, 0.54f, -0.61f, 0.95f, -0.75f)
                lineToRelative(0.55f, -0.18f)
                close()
                moveToRelative(6.4f, -7.29f)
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
                moveToRelative(0.44f, 10.64f)
                curveToRelative(0.2f, 0.14f, 0.31f, 0.37f, 0.31f, 0.61f)
                verticalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-7.46f)
                lineToRelative(-0.51f, 0.17f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.48f, -1.42f)
                lineToRelative(1.5f, -0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.68f, 0.1f)
                close()
                moveToRelative(1.81f, 3.11f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 6.5f, 0f)
                verticalLineToRelative(3.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.5f, 0f)
                verticalLineToRelative(-3.5f)
                close()
                moveToRelative(3.25f, -1.75f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(3.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 3.5f, 0f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                close()
            }
        }.build()
        return _Timer1024!!
    }

@Suppress("ObjectPropertyName")
private var _Timer1024: ImageVector? = null
