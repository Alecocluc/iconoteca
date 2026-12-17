package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Forgejo: ImageVector
    get() {
        if (_Forgejo != null) {
            return _Forgejo!!
        }
        _Forgejo = ImageVector.Builder(
            name = "Forgejo",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(261.5f, 1.2f)
                curveToRelative(34f, 0f, 61.6f, 27.6f, 61.6f, 61.6f)
                reflectiveCurveToRelative(-27.6f, 61.6f, -61.6f, 61.6f)
                curveToRelative(-23f, 0f, -43.1f, -12.7f, -53.7f, -31.4f)
                lineToRelative(-28.5f, 0f)
                curveToRelative(-24f, 0f, -47f, 9.5f, -64f, 26.5f)
                reflectiveCurveToRelative(-26.5f, 40f, -26.5f, 64f)
                lineToRelative(0f, 43.5f)
                curveToRelative(26f, -19.5f, 57.7f, -30.2f, 90.6f, -30.2f)
                lineToRelative(28.5f, 0f)
                curveToRelative(10.6f, -18.7f, 30.6f, -31.4f, 53.7f, -31.4f)
                curveToRelative(34f, 0f, 61.6f, 27.6f, 61.6f, 61.6f)
                reflectiveCurveToRelative(-27.6f, 61.6f, -61.6f, 61.6f)
                curveToRelative(-23f, 0f, -43.1f, -12.7f, -53.7f, -31.4f)
                lineToRelative(-28.5f, 0f)
                curveToRelative(-24f, 0f, -47f, 9.5f, -64f, 26.5f)
                reflectiveCurveToRelative(-26.5f, 40f, -26.5f, 64f)
                lineToRelative(0f, 47.8f)
                curveToRelative(18.7f, 10.6f, 31.4f, 30.6f, 31.4f, 53.6f)
                curveToRelative(0f, 34f, -27.6f, 61.6f, -61.6f, 61.6f)
                reflectiveCurveTo(-3f, 483.2f, -3f, 449.2f)
                curveToRelative(0f, -23f, 12.7f, -43.1f, 31.4f, -53.6f)
                lineToRelative(0f, -212f)
                curveToRelative(0f, -40f, 15.9f, -78.4f, 44.2f, -106.7f)
                reflectiveCurveToRelative(66.7f, -44.2f, 106.7f, -44.2f)
                lineToRelative(28.5f, 0f)
                curveToRelative(10.6f, -18.7f, 30.6f, -31.4f, 53.7f, -31.4f)
                close()
                moveTo(58.6f, 423.9f)
                curveToRelative(-14f, 0f, -25.3f, 11.3f, -25.3f, 25.3f)
                reflectiveCurveToRelative(11.3f, 25.4f, 25.3f, 25.4f)
                reflectiveCurveToRelative(25.4f, -11.4f, 25.4f, -25.4f)
                reflectiveCurveToRelative(-11.4f, -25.3f, -25.4f, -25.3f)
                close()
                moveTo(261.5f, 201.7f)
                arcToRelative(25.4f, 25.4f, 0f, true, false, 0f, 50.7f)
                arcToRelative(25.4f, 25.4f, 0f, true, false, 0f, -50.7f)
                close()
                moveToRelative(0f, -164.2f)
                arcToRelative(25.4f, 25.4f, 0f, true, false, 0f, 50.7f)
                arcToRelative(25.4f, 25.4f, 0f, true, false, 0f, -50.7f)
                close()
            }
        }.build()
        return _Forgejo!!
    }

@Suppress("ObjectPropertyName")
private var _Forgejo: ImageVector? = null
