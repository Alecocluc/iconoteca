package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MicrosoftPowerpointLogo: ImageVector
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
                moveTo(96f, 100f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(140f)
                horizontalLineTo(96f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(84f)
                verticalLineTo(108f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveTo(136f, 28f)
                arcTo(100.3f, 100.3f, 0f, false, false, 56f, 68f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(56f)
                arcTo(100f, 100f, 0f, true, false, 136f, 28f)
                close()
                moveToRelative(91.91f, 96f)
                horizontalLineTo(156f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineToRelative(-4f)
                verticalLineTo(36.09f)
                arcTo(92.13f, 92.13f, 0f, false, true, 227.91f, 124f)
                close()
                moveTo(132f, 36.1f)
                verticalLineTo(68f)
                horizontalLineTo(66.26f)
                arcTo(92.36f, 92.36f, 0f, false, true, 132f, 36.1f)
                close()
                moveTo(36f, 176f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 176f)
                close()
                moveToRelative(30.26f, 12f)
                horizontalLineTo(132f)
                verticalLineToRelative(31.9f)
                arcTo(92.36f, 92.36f, 0f, false, true, 66.26f, 188f)
                close()
                moveTo(140f, 219.91f)
                verticalLineTo(188f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(132f)
                horizontalLineToRelative(71.91f)
                arcTo(92.13f, 92.13f, 0f, false, true, 140f, 219.91f)
                close()
            }
        }.build()
        return _MicrosoftPowerpointLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftPowerpointLogo: ImageVector? = null
