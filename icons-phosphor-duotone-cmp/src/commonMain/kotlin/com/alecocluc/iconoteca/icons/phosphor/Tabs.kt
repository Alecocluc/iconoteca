package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Tabs: ImageVector
    get() {
        if (_Tabs != null) {
            return _Tabs!!
        }
        _Tabs = ImageVector.Builder(
            name = "Tabs",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 168f)
                horizontalLineTo(8f)
                lineTo(30.29f, 93.7f)
                arcTo(8f, 8f, 0f, false, true, 38f, 88f)
                horizontalLineToRelative(84.1f)
                arcToRelative(8f, 8f, 0f, false, true, 7.66f, 5.7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(255.66f, 165.7f)
                horizontalLineToRelative(0f)
                verticalLineToRelative(0f)
                arcToRelative(0.24f, 0.24f, 0f, false, false, 0f, -0.08f)
                lineTo(233.37f, 91.4f)
                arcTo(15.89f, 15.89f, 0f, false, false, 218.05f, 80f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(10.05f)
                lineToRelative(19.2f, 64f)
                horizontalLineTo(206f)
                lineTo(185.37f, 91.4f)
                arcTo(15.89f, 15.89f, 0f, false, false, 170.05f, 80f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(10.05f)
                lineToRelative(19.2f, 64f)
                horizontalLineTo(158f)
                lineTo(137.37f, 91.4f)
                arcTo(15.89f, 15.89f, 0f, false, false, 122.05f, 80f)
                horizontalLineTo(38f)
                arcTo(15.89f, 15.89f, 0f, false, false, 22.63f, 91.4f)
                lineTo(0.37f, 165.6f)
                lineToRelative(0f, 0.05f)
                verticalLineToRelative(0f)
                reflectiveCurveToRelative(0f, 0.05f, 0f, 0.08f)
                arcTo(8.1f, 8.1f, 0f, false, false, 0f, 168f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(248f)
                arcToRelative(8f, 8f, 0f, false, false, 7.66f, -10.3f)
                close()
                moveTo(38f, 96f)
                horizontalLineToRelative(84.1f)
                lineToRelative(19.2f, 64f)
                horizontalLineTo(18.75f)
                close()
            }
        }.build()
        return _Tabs!!
    }

@Suppress("ObjectPropertyName")
private var _Tabs: ImageVector? = null
