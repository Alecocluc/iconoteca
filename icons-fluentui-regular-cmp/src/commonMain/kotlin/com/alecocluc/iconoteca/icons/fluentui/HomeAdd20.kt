package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeAdd20: ImageVector
    get() {
        if (_HomeAdd20 != null) {
            return _HomeAdd20!!
        }
        _HomeAdd20 = ImageVector.Builder(
            name = "HomeAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2.39f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2f, 0f)
                lineToRelative(5.5f, 4.94f)
                curveToRelative(0.32f, 0.28f, 0.5f, 0.69f, 0.5f, 1.12f)
                verticalLineTo(9.6f)
                curveToRelative(-0.32f, -0.16f, -0.65f, -0.3f, -1f, -0.4f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, -0.38f)
                lineToRelative(-5.5f, -4.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, 0f)
                lineToRelative(-5.5f, 4.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, 0.38f)
                verticalLineToRelative(7.05f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.7f)
                curveToRelative(0.1f, 0.35f, 0.24f, 0.68f, 0.4f, 1f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineTo(8.45f)
                curveToRelative(0f, -0.43f, 0.18f, -0.84f, 0.5f, -1.12f)
                lineTo(9f, 2.39f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _HomeAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _HomeAdd20: ImageVector? = null
