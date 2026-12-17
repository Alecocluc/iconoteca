package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HomeAdd20: ImageVector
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
                moveTo(11f, 2.39f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2f, 0f)
                lineTo(3.5f, 7.33f)
                curveToRelative(-0.32f, 0.28f, -0.5f, 0.69f, -0.5f, 1.12f)
                verticalLineToRelative(7.05f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5.1f)
                arcTo(5.5f, 5.5f, 0f, false, true, 17f, 9.6f)
                verticalLineTo(8.45f)
                curveToRelative(0f, -0.43f, -0.18f, -0.84f, -0.5f, -1.12f)
                lineTo(11f, 2.39f)
                close()
                moveToRelative(8f, 12.11f)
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
