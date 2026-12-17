package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.MicrosoftExcelLogo: ImageVector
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
                moveTo(72f, 160f)
                arcToRelative(8f, 8f, 0f, false, true, -6.15f, -13.12f)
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
                arcTo(8f, 8f, 0f, false, true, 72f, 160f)
                close()
                moveToRelative(56f, 56f)
                horizontalLineTo(72f)
                verticalLineTo(192f)
                horizontalLineToRelative(56f)
                close()
                moveToRelative(0f, -152f)
                horizontalLineTo(72f)
                verticalLineTo(40f)
                horizontalLineToRelative(56f)
                close()
                moveToRelative(72f, 152f)
                horizontalLineTo(144f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(40f)
                close()
                moveToRelative(0f, -64f)
                horizontalLineTo(160f)
                verticalLineTo(104f)
                horizontalLineToRelative(40f)
                close()
                moveToRelative(0f, -64f)
                horizontalLineTo(160f)
                verticalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                verticalLineTo(40f)
                horizontalLineToRelative(56f)
                close()
            }
        }.build()
        return _MicrosoftExcelLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftExcelLogo: ImageVector? = null
