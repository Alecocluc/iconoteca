package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CatchingPokemon: ImageVector
    get() {
        if (_CatchingPokemon != null) {
            return _CatchingPokemon!!
        }
        _CatchingPokemon = ImageVector.Builder(
            name = "CatchingPokemon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                curveToRelative(4.08f, 0f, 7.45f, 3.05f, 7.94f, 7f)
                horizontalLineToRelative(-4.06f)
                curveToRelative(-0.45f, -1.73f, -2.02f, -3f, -3.88f, -3f)
                reflectiveCurveToRelative(-3.43f, 1.27f, -3.87f, 3f)
                horizontalLineTo(4.06f)
                curveTo(4.55f, 7.05f, 7.92f, 4f, 12f, 4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 2f)
                curveToRelative(4.08f, 0f, 7.45f, 3.05f, 7.94f, 7f)
                horizontalLineToRelative(-4.06f)
                curveToRelative(-0.45f, -1.73f, -2.02f, -3f, -3.88f, -3f)
                reflectiveCurveToRelative(-3.43f, 1.27f, -3.87f, 3f)
                horizontalLineTo(4.06f)
                curveTo(4.55f, 7.05f, 7.92f, 4f, 12f, 4f)
                close()
                moveToRelative(2f, 8f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                close()
                moveToRelative(-2f, 8f)
                curveToRelative(-4.08f, 0f, -7.45f, -3.05f, -7.94f, -7f)
                horizontalLineToRelative(4.06f)
                curveToRelative(0.44f, 1.73f, 2.01f, 3f, 3.87f, 3f)
                reflectiveCurveToRelative(3.43f, -1.27f, 3.87f, -3f)
                horizontalLineToRelative(4.06f)
                curveToRelative(-0.47f, 3.95f, -3.84f, 7f, -7.92f, 7f)
                close()
            }
        }.build()
        return _CatchingPokemon!!
    }

@Suppress("ObjectPropertyName")
private var _CatchingPokemon: ImageVector? = null
