package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Liquibase: ImageVector
    get() {
        if (_Liquibase != null) {
            return _Liquibase!!
        }
        _Liquibase = ImageVector.Builder(
            name = "Liquibase",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.01884f, 0f)
                curveTo(6.64997f, 0f, 2.96561f, 1.92248f, 2.96477f, 3.64555f)
                curveToRelative(0f, 1.72307f, 3.7271f, 3.64555f, 9.05571f, 3.64555f)
                curveToRelative(5.32776f, 0f, 9.05407f, -1.92248f, 9.05407f, -3.64555f)
                reflectiveCurveTo(17.34745f, 0f, 12.01885f, 0f)
                close()
                moveToRelative(9.0557f, 6.45057f)
                curveToRelative(-1.60226f, 1.28266f, -3.48576f, 1.72252f, -7.33205f, 2.64446f)
                curveToRelative(-5.3286f, 1.24155f, -10.81704f, 2.5238f, -10.81704f, 7.53195f)
                verticalLineToRelative(0.56035f)
                curveToRelative(2.00297f, -1.72282f, 5.60817f, -2.5234f, 9.13435f, -3.32441f)
                horizontalLineToRelative(0.0016f)
                curveToRelative(4.40704f, -1.00153f, 9.01311f, -2.04399f, 9.01311f, -4.60732f)
                close()
                moveToRelative(0f, 5.84927f)
                curveToRelative(-1.92272f, 1.56284f, -5.328f, 2.32433f, -8.6936f, 3.0852f)
                curveToRelative(-4.64743f, 1.0419f, -9.45549f, 2.123f, -9.45549f, 5.0071f)
                curveToRelative(0f, 0.64174f, 0.52143f, 1.3229f, 1.4828f, 1.92353f)
                curveToRelative(1.92356f, -1.28181f, 4.92803f, -2.0026f, 7.81212f, -2.68377f)
                curveToRelative(4.36724f, -1.04106f, 8.85418f, -2.12278f, 8.85418f, -4.80721f)
                close()
                moveToRelative(0f, 5.64937f)
                curveToRelative(-1.88329f, 1.60227f, -5.2489f, 2.40461f, -8.49371f, 3.16548f)
                curveToRelative(-2.36398f, 0.56206f, -4.76777f, 1.1223f, -6.45057f, 1.96286f)
                curveTo(7.65283f, 23.63961f, 9.69593f, 24f, 12.02048f, 24f)
                curveToRelative(5.28834f, 0f, 9.05407f, -1.88469f, 9.05407f, -3.64719f)
                close()
            }
        }.build()
        return _Liquibase!!
    }

@Suppress("ObjectPropertyName")
private var _Liquibase: ImageVector? = null
