package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Minutemailer: ImageVector
    get() {
        if (_Minutemailer != null) {
            return _Minutemailer!!
        }
        _Minutemailer = ImageVector.Builder(
            name = "Minutemailer",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.187f, 19.181f)
                lineTo(24f, 4.755f)
                lineTo(0f, 12.386f)
                lineToRelative(9.196f, 1.963f)
                lineToRelative(0.043f, 4.896f)
                lineToRelative(2.759f, -2.617f)
                lineToRelative(-2.147f, -2.076f)
                lineToRelative(7.336f, 4.63f)
                close()
            }
        }.build()
        return _Minutemailer!!
    }

@Suppress("ObjectPropertyName")
private var _Minutemailer: ImageVector? = null
