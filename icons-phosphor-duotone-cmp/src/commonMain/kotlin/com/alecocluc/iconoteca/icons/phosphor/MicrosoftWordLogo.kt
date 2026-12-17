package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MicrosoftWordLogo: ImageVector
    get() {
        if (_MicrosoftWordLogo != null) {
            return _MicrosoftWordLogo!!
        }
        _MicrosoftWordLogo = ImageVector.Builder(
            name = "MicrosoftWordLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(144f)
                arcTo(8f, 8f, 0f, false, true, 152f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 24f)
                horizontalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 56f, 40f)
                verticalLineTo(64f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(56f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 200f, 24f)
                close()
                moveToRelative(-40f, 80f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(48f)
                horizontalLineTo(160f)
                close()
                moveTo(72f, 40f)
                horizontalLineTo(200f)
                verticalLineTo(88f)
                horizontalLineTo(160f)
                verticalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(72f)
                close()
                moveTo(40f, 80f)
                horizontalLineTo(144f)
                verticalLineToRelative(79.83f)
                curveToRelative(0f, 0.06f, 0f, 0.11f, 0f, 0.17f)
                reflectiveCurveToRelative(0f, 0.11f, 0f, 0.17f)
                verticalLineTo(176f)
                horizontalLineTo(40f)
                close()
                moveTo(72f, 216f)
                verticalLineTo(192f)
                horizontalLineToRelative(72f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(48f)
                close()
                moveToRelative(-3.76f, -62.06f)
                lineToRelative(-12f, -48f)
                arcToRelative(8f, 8f, 0f, true, true, 15.52f, -3.88f)
                lineToRelative(6.76f, 27f)
                lineToRelative(6.32f, -12.66f)
                arcToRelative(8f, 8f, 0f, false, true, 14.32f, 0f)
                lineToRelative(6.32f, 12.66f)
                lineToRelative(6.76f, -27f)
                arcToRelative(8f, 8f, 0f, false, true, 15.52f, 3.88f)
                lineToRelative(-12f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -6.89f, 6f)
                arcToRelative(8.46f, 8.46f, 0f, false, true, -0.87f, 0.05f)
                arcToRelative(8f, 8f, 0f, false, true, -7.16f, -4.42f)
                lineTo(92f, 137.89f)
                lineToRelative(-8.84f, 17.69f)
                arcToRelative(8f, 8f, 0f, false, true, -14.92f, -1.64f)
                close()
            }
        }.build()
        return _MicrosoftWordLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftWordLogo: ImageVector? = null
