package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.NoAccounts: ImageVector
    get() {
        if (_NoAccounts != null) {
            return _NoAccounts!!
        }
        _NoAccounts = ImageVector.Builder(
            name = "NoAccounts",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6f)
                curveToRelative(-0.52f, 0f, -1f, 0.12f, -1.44f, 0.32f)
                lineToRelative(4.62f, 4.62f)
                curveToRelative(0.2f, -0.44f, 0.32f, -0.92f, 0.32f, -1.44f)
                curveTo(15.5f, 7.57f, 13.93f, 6f, 12f, 6f)
                close()
                moveToRelative(0f, -4f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveTo(4f, 12f)
                curveToRelative(0f, -1.85f, 0.63f, -3.55f, 1.69f, -4.9f)
                lineToRelative(2.86f, 2.86f)
                arcToRelative(3.47f, 3.47f, 0f, false, false, 2.99f, 2.99f)
                lineToRelative(2.2f, 2.2f)
                curveToRelative(-0.57f, -0.1f, -1.15f, -0.15f, -1.74f, -0.15f)
                curveToRelative(-2.32f, 0f, -4.45f, 0.8f, -6.14f, 2.12f)
                arcTo(7.957f, 7.957f, 0f, false, true, 4f, 12f)
                close()
                moveToRelative(8f, 8f)
                curveToRelative(-1.74f, 0f, -3.34f, -0.56f, -4.65f, -1.5f)
                curveTo(8.66f, 17.56f, 10.26f, 17f, 12f, 17f)
                reflectiveCurveToRelative(3.34f, 0.56f, 4.65f, 1.5f)
                curveToRelative(-1.31f, 0.94f, -2.91f, 1.5f, -4.65f, 1.5f)
                close()
                moveToRelative(6.31f, -3.1f)
                lineTo(7.1f, 5.69f)
                arcTo(7.902f, 7.902f, 0f, false, true, 12f, 4f)
                curveToRelative(4.42f, 0f, 8f, 3.58f, 8f, 8f)
                curveToRelative(0f, 1.85f, -0.63f, 3.54f, -1.69f, 4.9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7.35f, 18.5f)
                curveToRelative(1.31f, 0.94f, 2.91f, 1.5f, 4.65f, 1.5f)
                reflectiveCurveToRelative(3.34f, -0.56f, 4.65f, -1.5f)
                curveTo(15.34f, 17.56f, 13.74f, 17f, 12f, 17f)
                reflectiveCurveToRelative(-3.34f, 0.56f, -4.65f, 1.5f)
                close()
                moveToRelative(7.83f, -7.56f)
                lineToRelative(-4.62f, -4.62f)
                curveTo(11f, 6.12f, 11.48f, 6f, 12f, 6f)
                curveToRelative(1.93f, 0f, 3.5f, 1.57f, 3.5f, 3.5f)
                curveToRelative(0f, 0.52f, -0.12f, 1f, -0.32f, 1.44f)
                close()
            }
        }.build()
        return _NoAccounts!!
    }

@Suppress("ObjectPropertyName")
private var _NoAccounts: ImageVector? = null
