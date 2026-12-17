package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SportsMma: ImageVector
    get() {
        if (_SportsMma != null) {
            return _SportsMma!!
        }
        _SportsMma = ImageVector.Builder(
            name = "SportsMma",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(15f, 5f)
                horizontalLineTo(7f)
                verticalLineToRelative(5.6f)
                curveToRelative(0f, 0.14f, 0.64f, 3.4f, 0.64f, 3.4f)
                horizontalLineToRelative(8.72f)
                reflectiveCurveToRelative(0.64f, -3.26f, 0.64f, -3.4f)
                verticalLineTo(10f)
                horizontalLineToRelative(-2f)
                verticalLineTo(5f)
                close()
                moveToRelative(-1f, 5f)
                horizontalLineTo(8f)
                verticalLineTo(7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 20f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(8f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                close()
                moveTo(18f, 7f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(7f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(5.8f)
                curveToRelative(0f, 0.13f, 0.01f, 0.26f, 0.04f, 0.39f)
                lineToRelative(0.8f, 4f)
                curveToRelative(0.09f, 0.47f, 0.5f, 0.8f, 0.98f, 0.8f)
                horizontalLineTo(17f)
                curveToRelative(0.55f, 0f, 1.09f, -0.44f, 1.2f, -0.98f)
                lineToRelative(0.77f, -3.83f)
                curveToRelative(0.02f, -0.12f, 0.03f, -0.25f, 0.03f, -0.38f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(-1f, 3.6f)
                curveToRelative(0f, 0.13f, -0.64f, 3.4f, -0.64f, 3.4f)
                horizontalLineTo(7.64f)
                reflectiveCurveTo(7f, 10.74f, 7f, 10.6f)
                verticalLineTo(5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(3f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _SportsMma!!
    }

@Suppress("ObjectPropertyName")
private var _SportsMma: ImageVector? = null
