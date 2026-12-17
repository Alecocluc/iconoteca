package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MicrosoftExcelLogo: ImageVector
    get() {
        if (_MicrosoftExcelLogo != null) {
            return _MicrosoftExcelLogo!!
        }
        _MicrosoftExcelLogo = ImageVector.Builder(
            name = "MicrosoftExcelLogo",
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
                moveToRelative(40f, -16f)
                horizontalLineTo(160f)
                verticalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                verticalLineTo(40f)
                horizontalLineToRelative(56f)
                close()
                moveTo(72f, 40f)
                horizontalLineToRelative(56f)
                verticalLineTo(64f)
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
                moveTo(72f, 192f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(24f)
                horizontalLineTo(72f)
                close()
                moveToRelative(72f, 24f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(48f)
                close()
                moveTo(65.85f, 146.88f)
                lineTo(81.59f, 128f)
                lineTo(65.85f, 109.12f)
                arcToRelative(8f, 8f, 0f, false, true, 12.3f, -10.24f)
                lineTo(92f, 115.5f)
                lineToRelative(13.85f, -16.62f)
                arcToRelative(8f, 8f, 0f, true, true, 12.3f, 10.24f)
                lineTo(102.41f, 128f)
                lineToRelative(15.74f, 18.88f)
                arcToRelative(8f, 8f, 0f, false, true, -12.3f, 10.24f)
                lineTo(92f, 140.5f)
                lineTo(78.15f, 157.12f)
                arcToRelative(8f, 8f, 0f, false, true, -12.3f, -10.24f)
                close()
            }
        }.build()
        return _MicrosoftExcelLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftExcelLogo: ImageVector? = null
