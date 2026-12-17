package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MicrosoftOutlookLogo: ImageVector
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
                moveTo(88f, 100f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 88f, 100f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 88f, 148f)
                close()
                moveToRelative(128f, -40f)
                horizontalLineTo(204f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(68f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(76f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(120f)
                arcTo(12f, 12f, 0f, false, false, 216f, 108f)
                close()
                moveToRelative(-57.17f, 56f)
                lineTo(220f, 119.84f)
                arcToRelative(0.78f, 0.78f, 0f, false, true, 0f, 0.16f)
                verticalLineToRelative(88f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 0.17f)
                close()
                moveToRelative(52.8f, -48f)
                lineTo(204f, 121.51f)
                verticalLineTo(116f)
                close()
                moveTo(108f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(79.29f)
                lineToRelative(-44f, 31.78f)
                lineToRelative(-4f, -2.89f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(108f)
                close()
                moveTo(36f, 176f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 176f)
                close()
                moveToRelative(48f, 32f)
                verticalLineTo(188f)
                horizontalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineToRelative(-9.95f)
                lineTo(211.63f, 212f)
                horizontalLineTo(88f)
                arcTo(4f, 4f, 0f, false, true, 84f, 208f)
                close()
            }
        }.build()
        return _MicrosoftOutlookLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftOutlookLogo: ImageVector? = null
