package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabasePerson20: ImageVector
    get() {
        if (_DatabasePerson20 != null) {
            return _DatabasePerson20!!
        }
        _DatabasePerson20 = ImageVector.Builder(
            name = "DatabasePerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 5f)
                curveToRelative(0f, 1.66f, -2.69f, 3f, -6f, 3f)
                reflectiveCurveTo(4f, 6.66f, 4f, 5f)
                reflectiveCurveToRelative(2.69f, -3f, 6f, -3f)
                reflectiveCurveToRelative(6f, 1.34f, 6f, 3f)
                close()
                moveToRelative(-1.31f, 3.02f)
                curveToRelative(0.28f, -0.14f, 0.55f, -0.3f, 0.81f, -0.49f)
                curveToRelative(0f, 0.81f, -0.7f, 1.44f, -1.41f, 1.82f)
                arcToRelative(3f, 3f, 0f, false, false, -0.82f, 4.66f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11f, 16.5f)
                curveToRelative(0f, 0.49f, 0.1f, 0.97f, 0.33f, 1.43f)
                curveToRelative(-0.43f, 0.04f, -0.87f, 0.07f, -1.33f, 0.07f)
                curveToRelative(-3.31f, 0f, -6f, -1.34f, -6f, -3f)
                verticalLineTo(7.12f)
                curveToRelative(0.38f, 0.36f, 0.84f, 0.66f, 1.31f, 0.9f)
                curveTo(6.56f, 8.64f, 8.22f, 9f, 10f, 9f)
                curveToRelative(1.78f, 0f, 3.44f, -0.36f, 4.69f, -0.98f)
                close()
                moveTo(17.5f, 12f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(12f, 17.75f, 12f, 16.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _DatabasePerson20!!
    }

@Suppress("ObjectPropertyName")
private var _DatabasePerson20: ImageVector? = null
