package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MicrosoftOutlookLogo: ImageVector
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
                moveTo(118f, 128f)
                arcToRelative(30f, 30f, 0f, true, false, -30f, 30f)
                arcTo(30f, 30f, 0f, false, false, 118f, 128f)
                close()
                moveToRelative(-48f, 0f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 70f, 128f)
                close()
                moveToRelative(146f, -22f)
                horizontalLineTo(206f)
                verticalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(112f)
                arcTo(14f, 14f, 0f, false, false, 98f, 48f)
                verticalLineTo(66f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(74f)
                verticalLineToRelative(18f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(120f)
                arcTo(14f, 14f, 0f, false, false, 216f, 106f)
                close()
                moveToRelative(-53.75f, 58f)
                lineTo(218f, 123.73f)
                verticalLineToRelative(80.54f)
                close()
                moveTo(110f, 48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(78.27f)
                lineTo(152f, 156.6f)
                lineToRelative(-2f, -1.45f)
                verticalLineTo(80f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(110f)
                close()
                moveTo(38f, 176f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(96f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(96f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcTo(2f, 2f, 0f, false, true, 38f, 176f)
                close()
                moveToRelative(48f, 32f)
                verticalLineTo(190f)
                horizontalLineToRelative(50f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineToRelative(-6f)
                lineToRelative(55.44f, 40f)
                horizontalLineTo(88f)
                arcTo(2f, 2f, 0f, false, true, 86f, 208f)
                close()
            }
        }.build()
        return _MicrosoftOutlookLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftOutlookLogo: ImageVector? = null
