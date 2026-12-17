package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.MicrosoftOutlookLogo: ImageVector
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
                moveTo(88f, 144f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 88f, 144f)
                close()
                moveToRelative(144f, -24f)
                verticalLineToRelative(88f)
                arcToRelative(16f, 16f, 0f, false, true, -5f, 11.61f)
                arcToRelative(8.8f, 8.8f, 0f, false, true, -0.72f, 0.65f)
                arcTo(15.93f, 15.93f, 0f, false, true, 216f, 224f)
                horizontalLineTo(88f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(192f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, true, 40f, 64f)
                horizontalLineTo(96f)
                verticalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(56f)
                horizontalLineToRelative(8f)
                arcToRelative(15.94f, 15.94f, 0f, false, true, 10f, 3.54f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(0.14f, 0.11f)
                arcToRelative(6.78f, 6.78f, 0f, false, true, 0.74f, 0.68f)
                arcTo(15.93f, 15.93f, 0f, false, true, 232f, 120f)
                close()
                moveTo(112f, 64f)
                horizontalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(74.13f)
                lineToRelative(40f, -28.89f)
                verticalLineTo(48f)
                horizontalLineTo(112f)
                close()
                moveTo(88f, 160f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                arcTo(32f, 32f, 0f, false, false, 88f, 160f)
                close()
                moveToRelative(111.26f, 48f)
                lineTo(152f, 173.87f)
                verticalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(88f)
                verticalLineToRelative(16f)
                close()
                moveTo(216f, 127.65f)
                lineTo(165.66f, 164f)
                lineTo(216f, 200.35f)
                close()
            }
        }.build()
        return _MicrosoftOutlookLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftOutlookLogo: ImageVector? = null
