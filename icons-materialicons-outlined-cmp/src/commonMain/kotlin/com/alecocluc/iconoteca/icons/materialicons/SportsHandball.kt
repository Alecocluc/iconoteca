package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SportsHandball: ImageVector
    get() {
        if (_SportsHandball != null) {
            return _SportsHandball!!
        }
        _SportsHandball = ImageVector.Builder(
            name = "SportsHandball",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.27f, 6f)
                curveToRelative(-0.55f, 0.95f, -0.22f, 2.18f, 0.73f, 2.73f)
                curveToRelative(0.95f, 0.55f, 2.18f, 0.22f, 2.73f, -0.73f)
                curveToRelative(0.55f, -0.95f, 0.22f, -2.18f, -0.73f, -2.73f)
                curveToRelative(-0.95f, -0.55f, -2.18f, -0.22f, -2.73f, 0.73f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.84f, 10.41f)
                lineToRelative(-2.6f, -1.5f)
                curveToRelative(-2.38f, -1.38f, -3.2f, -4.44f, -1.82f, -6.82f)
                lineToRelative(-1.73f, -1f)
                curveTo(8.1f, 3.83f, 8.6f, 7.21f, 10.66f, 9.4f)
                lineToRelative(-5.15f, 8.92f)
                lineToRelative(1.73f, 1f)
                lineToRelative(1.5f, -2.6f)
                lineToRelative(1.73f, 1f)
                lineToRelative(-3f, 5.2f)
                lineToRelative(1.73f, 1f)
                lineToRelative(6.29f, -10.89f)
                arcToRelative(5.002f, 5.002f, 0f, false, true, 0.31f, 5.46f)
                lineToRelative(1.73f, 1f)
                curveToRelative(1.6f, -2.75f, 1.28f, -6.58f, -1.69f, -9.08f)
                close()
                moveTo(12.75f, 3.8f)
                curveToRelative(0.72f, 0.41f, 1.63f, 0.17f, 2.05f, -0.55f)
                curveToRelative(0.41f, -0.72f, 0.17f, -1.63f, -0.55f, -2.05f)
                arcToRelative(1.501f, 1.501f, 0f, false, false, -1.5f, 2.6f)
                close()
            }
        }.build()
        return _SportsHandball!!
    }

@Suppress("ObjectPropertyName")
private var _SportsHandball: ImageVector? = null
