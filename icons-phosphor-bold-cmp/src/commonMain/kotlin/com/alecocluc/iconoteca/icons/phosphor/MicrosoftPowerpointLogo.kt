package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MicrosoftPowerpointLogo: ImageVector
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
            ) {
                moveTo(96f, 92f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -56f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(92f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
                moveTo(136f, 20f)
                arcTo(107.49f, 107.49f, 0f, false, false, 55.5f, 56f)
                horizontalLineTo(36f)
                arcTo(20f, 20f, 0f, false, false, 16f, 76f)
                verticalLineTo(180f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(55.5f)
                arcTo(108f, 108f, 0f, true, false, 136f, 20f)
                close()
                moveToRelative(0f, 24f)
                arcToRelative(84.12f, 84.12f, 0f, false, true, 83.13f, 72f)
                horizontalLineTo(168f)
                verticalLineTo(76f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(92.68f)
                arcTo(83.67f, 83.67f, 0f, false, true, 136f, 44f)
                close()
                moveTo(40f, 80f)
                horizontalLineTo(144f)
                verticalLineToRelative(96f)
                horizontalLineTo(40f)
                close()
                moveToRelative(96f, 132f)
                arcToRelative(83.67f, 83.67f, 0f, false, true, -43.32f, -12f)
                horizontalLineTo(148f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(140f)
                horizontalLineToRelative(51.13f)
                arcTo(84.12f, 84.12f, 0f, false, true, 136f, 212f)
                close()
            }
        }.build()
        return _MicrosoftPowerpointLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftPowerpointLogo: ImageVector? = null
