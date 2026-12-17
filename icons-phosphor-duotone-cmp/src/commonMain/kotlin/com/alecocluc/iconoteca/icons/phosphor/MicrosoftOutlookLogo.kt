package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MicrosoftOutlookLogo: ImageVector
    get() {
        if (_MicrosoftOutlookLogo != null) {
            return _MicrosoftOutlookLogo!!
        }
        _MicrosoftOutlookLogo = ImageVector.Builder(
            name = "MicrosoftOutlookLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(144f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(96f)
                arcTo(8f, 8f, 0f, false, true, 144f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(88f, 96f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 88f, 96f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 88f, 144f)
                close()
                moveToRelative(128f, -40f)
                horizontalLineToRelative(-8f)
                verticalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(112f)
                arcTo(16f, 16f, 0f, false, false, 96f, 48f)
                verticalLineTo(64f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(72f)
                verticalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(120f)
                arcTo(16f, 16f, 0f, false, false, 216f, 104f)
                close()
                moveTo(112f, 48f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(77.24f)
                lineToRelative(-40f, 28.89f)
                verticalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(112f)
                close()
                moveTo(40f, 176f)
                verticalLineTo(80f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(96f)
                horizontalLineTo(40f)
                close()
                moveToRelative(48f, 32f)
                verticalLineTo(192f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineToRelative(-2.13f)
                lineTo(199.26f, 208f)
                close()
                moveToRelative(128f, -7.65f)
                lineTo(165.66f, 164f)
                lineTo(216f, 127.65f)
                close()
            }
        }.build()
        return _MicrosoftOutlookLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftOutlookLogo: ImageVector? = null
