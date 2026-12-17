package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.IntegrationInstructions: ImageVector
    get() {
        if (_IntegrationInstructions != null) {
            return _IntegrationInstructions!!
        }
        _IntegrationInstructions = ImageVector.Builder(
            name = "IntegrationInstructions",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 3f)
                horizontalLineToRelative(-6.18f)
                curveTo(14.4f, 1.84f, 13.3f, 1f, 12f, 1f)
                reflectiveCurveToRelative(-2.4f, 0.84f, -2.82f, 2f)
                horizontalLineTo(3f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(18f)
                verticalLineTo(3f)
                close()
                moveTo(11f, 14.17f)
                lineToRelative(-1.41f, 1.42f)
                lineTo(6f, 12f)
                lineToRelative(3.59f, -3.59f)
                lineTo(11f, 9.83f)
                lineTo(8.83f, 12f)
                lineTo(11f, 14.17f)
                close()
                moveToRelative(1f, -9.92f)
                curveToRelative(-0.41f, 0f, -0.75f, -0.34f, -0.75f, -0.75f)
                reflectiveCurveToRelative(0.34f, -0.75f, 0.75f, -0.75f)
                reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f)
                reflectiveCurveToRelative(-0.34f, 0.75f, -0.75f, 0.75f)
                close()
                moveToRelative(2.41f, 11.34f)
                lineTo(13f, 14.17f)
                lineTo(15.17f, 12f)
                lineTo(13f, 9.83f)
                lineToRelative(1.41f, -1.42f)
                lineTo(18f, 12f)
                lineToRelative(-3.59f, 3.59f)
                close()
            }
        }.build()
        return _IntegrationInstructions!!
    }

@Suppress("ObjectPropertyName")
private var _IntegrationInstructions: ImageVector? = null
