package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Maildotcom: ImageVector
    get() {
        if (_Maildotcom != null) {
            return _Maildotcom!!
        }
        _Maildotcom = ImageVector.Builder(
            name = "Maildotcom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.017f, -0.0085f)
                horizontalLineTo(0f)
                verticalLineTo(15.66f)
                curveToRelative(0f, 1.4057f, 0.96f, 2.5714f, 2.2457f, 2.9143f)
                lineTo(24f, 24.0085f)
                verticalLineTo(5.9915f)
                curveToRelative(0.0172f, -3.3086f, -2.6743f, -6f, -5.9828f, -6f)
                close()
                moveToRelative(3f, 15.6685f)
                horizontalLineTo(18f)
                verticalLineTo(8.7857f)
                curveToRelative(0f, -0.6685f, -0.223f, -2.2285f, -2.2115f, -2.2285f)
                curveToRelative(-1.32f, 0f, -2.28f, 0.9085f, -2.28f, 2.2285f)
                verticalLineTo(15.66f)
                horizontalLineToRelative(-3.0171f)
                verticalLineTo(8.7857f)
                curveToRelative(0f, -0.6685f, -0.2057f, -2.2285f, -2.1943f, -2.2285f)
                curveToRelative(-1.3543f, 0f, -2.28f, 0.9085f, -2.28f, 2.2285f)
                verticalLineTo(15.66f)
                horizontalLineTo(3f)
                verticalLineTo(3.6086f)
                horizontalLineToRelative(5.297f)
                curveToRelative(1.5943f, 0f, 2.8971f, 0.6343f, 3.7371f, 1.6629f)
                curveToRelative(0.8915f, -1.0286f, 2.2115f, -1.6629f, 3.7372f, -1.6629f)
                curveToRelative(3.2914f, 0f, 5.2285f, 2.1771f, 5.2285f, 5.2457f)
                lineToRelative(0.0172f, 6.8057f)
                close()
            }
        }.build()
        return _Maildotcom!!
    }

@Suppress("ObjectPropertyName")
private var _Maildotcom: ImageVector? = null
