package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MicrosoftOutlookLogo: ImageVector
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
            ) {
                moveTo(88f, 92f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 88f, 92f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 88f, 140f)
                close()
                moveToRelative(128f, -40f)
                horizontalLineToRelative(-4f)
                verticalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(112f)
                arcTo(20f, 20f, 0f, false, false, 92f, 40f)
                verticalLineTo(56f)
                horizontalLineTo(36f)
                arcTo(20f, 20f, 0f, false, false, 16f, 76f)
                verticalLineTo(180f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(68f)
                verticalLineToRelative(16f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(120f)
                arcTo(20f, 20f, 0f, false, false, 216f, 100f)
                close()
                moveToRelative(-44.45f, 68f)
                lineTo(212f, 136.54f)
                verticalLineToRelative(62.92f)
                close()
                moveTo(116f, 44f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(80.8f)
                lineToRelative(-28f, 21.78f)
                verticalLineTo(76f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(116f)
                close()
                moveTo(40f, 80f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(96f)
                horizontalLineTo(40f)
                close()
                moveTo(92f, 200f)
                horizontalLineToRelative(48f)
                arcToRelative(20f, 20f, 0f, false, false, 18.28f, -11.92f)
                lineTo(189f, 212f)
                horizontalLineTo(92f)
                close()
            }
        }.build()
        return _MicrosoftOutlookLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftOutlookLogo: ImageVector? = null
