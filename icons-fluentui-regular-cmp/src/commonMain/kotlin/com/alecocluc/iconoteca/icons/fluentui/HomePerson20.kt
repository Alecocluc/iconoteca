package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomePerson20: ImageVector
    get() {
        if (_HomePerson20 != null) {
            return _HomePerson20!!
        }
        _HomePerson20 = ImageVector.Builder(
            name = "HomePerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 14f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                curveToRelative(0f, 1.24f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(11f, 16.75f, 11f, 15.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                close()
                moveTo(9f, 2.39f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2f, 0f)
                lineToRelative(5.5f, 4.95f)
                curveToRelative(0.32f, 0.28f, 0.5f, 0.69f, 0.5f, 1.11f)
                verticalLineToRelative(0.9f)
                curveToRelative(-0.26f, -0.4f, -0.6f, -0.72f, -1f, -0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.16f, -0.32f)
                lineToRelative(-5.5f, -4.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.67f, 0f)
                lineToRelative(-5.5f, 4.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, 0.37f)
                verticalLineToRelative(7.05f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5.54f)
                curveToRelative(0.05f, 0.35f, 0.16f, 0.69f, 0.33f, 1f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineTo(8.45f)
                curveToRelative(0f, -0.42f, 0.18f, -0.83f, 0.5f, -1.11f)
                lineTo(9f, 2.39f)
                close()
                moveTo(14.5f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
            }
        }.build()
        return _HomePerson20!!
    }

@Suppress("ObjectPropertyName")
private var _HomePerson20: ImageVector? = null
