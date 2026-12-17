package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Hamburger: ImageVector
    get() {
        if (_Hamburger != null) {
            return _Hamburger!!
        }
        _Hamburger = ImageVector.Builder(
            name = "Hamburger",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 384f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                curveToRelative(0f, 44.2f, 35.8f, 80f, 80f, 80f)
                lineToRelative(288f, 0f)
                curveToRelative(44.2f, 0f, 80f, -35.8f, 80f, -80f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineTo(48f, 384f)
                close()
                moveTo(32f, 202f)
                curveToRelative(0f, 12.2f, 9.9f, 22f, 22f, 22f)
                lineTo(458f, 224f)
                curveToRelative(12.2f, 0f, 22f, -9.9f, 22f, -22f)
                curveToRelative(0f, -17.2f, -2.6f, -34.4f, -10.8f, -49.5f)
                curveToRelative(-22.2f, -40.8f, -82.3f, -120.5f, -213.2f, -120.5f)
                reflectiveCurveTo(65f, 111.6f, 42.8f, 152.5f)
                curveTo(34.6f, 167.6f, 32f, 184.8f, 32f, 202f)
                close()
                moveTo(0f, 304f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(448f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(32f, 272f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                close()
                moveTo(256f, 72f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                close()
                moveTo(120f, 128f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
                moveToRelative(248f, -24f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                close()
            }
        }.build()
        return _Hamburger!!
    }

@Suppress("ObjectPropertyName")
private var _Hamburger: ImageVector? = null
