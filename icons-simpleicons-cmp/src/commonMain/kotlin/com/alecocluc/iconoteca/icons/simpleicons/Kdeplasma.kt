package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kdeplasma: ImageVector
    get() {
        if (_Kdeplasma != null) {
            return _Kdeplasma!!
        }
        _Kdeplasma = ImageVector.Builder(
            name = "Kdeplasma",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 0f)
                curveToRelative(-0.831f, 0f, -1.5f, 0.669f, -1.5f, 1.5f)
                reflectiveCurveTo(5.169f, 3f, 6f, 3f)
                reflectiveCurveToRelative(1.5f, -0.669f, 1.5f, -1.5f)
                reflectiveCurveTo(6.831f, 0f, 6f, 0f)
                moveToRelative(10.5f, 0f)
                lineToRelative(-3f, 3f)
                lineTo(18f, 7.5f)
                lineTo(13.5f, 12f)
                lineToRelative(3f, 3f)
                lineToRelative(4.5f, -4.5f)
                lineToRelative(3f, -3f)
                close()
                moveTo(2.25f, 9f)
                arcTo(2.245f, 2.245f, 0f, false, false, 0f, 11.25f)
                arcToRelative(2.245f, 2.245f, 0f, false, false, 2.25f, 2.25f)
                arcToRelative(2.245f, 2.245f, 0f, false, false, 2.25f, -2.25f)
                arcTo(2.245f, 2.245f, 0f, false, false, 2.25f, 9f)
                moveTo(9f, 18f)
                curveToRelative(-1.662f, 0f, -3f, 1.338f, -3f, 3f)
                reflectiveCurveToRelative(1.338f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.338f, 3f, -3f)
                reflectiveCurveToRelative(-1.338f, -3f, -3f, -3f)
            }
        }.build()
        return _Kdeplasma!!
    }

@Suppress("ObjectPropertyName")
private var _Kdeplasma: ImageVector? = null
