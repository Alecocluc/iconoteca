package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MicrosoftPowerpointLogo: ImageVector
    get() {
        if (_MicrosoftPowerpointLogo != null) {
            return _MicrosoftPowerpointLogo!!
        }
        _MicrosoftPowerpointLogo = ImageVector.Builder(
            name = "MicrosoftPowerpointLogo",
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
                moveTo(96f, 96f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(8f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, -48f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(88f)
                verticalLineTo(112f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveTo(136f, 24f)
                arcTo(104.33f, 104.33f, 0f, false, false, 54f, 64f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(54f)
                arcTo(104f, 104f, 0f, true, false, 136f, 24f)
                close()
                moveToRelative(87.63f, 96f)
                horizontalLineTo(160f)
                verticalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                verticalLineTo(40.37f)
                arcTo(88.13f, 88.13f, 0f, false, true, 223.63f, 120f)
                close()
                moveTo(128f, 40.37f)
                verticalLineTo(64f)
                horizontalLineTo(75.63f)
                arcTo(88.36f, 88.36f, 0f, false, true, 128f, 40.37f)
                close()
                moveTo(40f, 80f)
                horizontalLineTo(144f)
                verticalLineToRelative(47.9f)
                arcToRelative(0.51f, 0.51f, 0f, false, false, 0f, 0.2f)
                verticalLineTo(176f)
                horizontalLineTo(40f)
                close()
                moveToRelative(88f, 112f)
                verticalLineToRelative(23.63f)
                arcTo(88.36f, 88.36f, 0f, false, true, 75.63f, 192f)
                close()
                moveToRelative(16f, 23.63f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(136f)
                horizontalLineToRelative(63.63f)
                arcTo(88.13f, 88.13f, 0f, false, true, 144f, 215.63f)
                close()
            }
        }.build()
        return _MicrosoftPowerpointLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftPowerpointLogo: ImageVector? = null
