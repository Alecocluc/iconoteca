package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Timer1024: ImageVector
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
                arcToRelative(4.28f, 4.28f, 0f, false, false, -4.38f, 2.2f)
                verticalLineToRelative(-0.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.3f, -1.66f)
                lineToRelative(-0.95f, 0.32f)
                verticalLineTo(8.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(13.34f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.25f, 2.64f)
                verticalLineToRelative(6f)
                curveToRelative(-0.17f, 0.02f, -0.33f, 0.02f, -0.5f, 0.02f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 0f, -17f)
                close()
                moveToRelative(7.17f, 0.12f)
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
