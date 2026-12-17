package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MicrosoftTeamsLogo: ImageVector
    get() {
        if (_MicrosoftTeamsLogo != null) {
            return _MicrosoftTeamsLogo!!
        }
        _MicrosoftTeamsLogo = ImageVector.Builder(
            name = "MicrosoftTeamsLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(82f, 110f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(94f)
                verticalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveTo(230f, 92.74f)
                verticalLineTo(152f)
                arcTo(38.05f, 38.05f, 0f, false, true, 194f, 190f)
                arcTo(62f, 62f, 0f, false, true, 78f, 190f)
                horizontalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(80f)
                arcTo(14f, 14f, 0f, false, true, 40f, 66f)
                horizontalLineTo(99.34f)
                arcToRelative(38f, 38f, 0f, false, true, 70f, -28.19f)
                arcTo(30f, 30f, 0f, false, true, 208f, 82f)
                horizontalLineToRelative(11.28f)
                arcTo(10.75f, 10.75f, 0f, false, true, 230f, 92.74f)
                close()
                moveTo(173.42f, 49.45f)
                arcTo(37.28f, 37.28f, 0f, false, true, 174f, 56f)
                arcToRelative(38f, 38f, 0f, false, true, -10.28f, 26f)
                horizontalLineTo(184f)
                arcToRelative(18f, 18f, 0f, true, false, -10.58f, -32.55f)
                close()
                moveTo(112f, 66f)
                horizontalLineToRelative(24f)
                arcToRelative(14f, 14f, 0f, false, true, 13.84f, 12f)
                arcTo(26f, 26f, 0f, true, false, 112f, 66f)
                close()
                moveTo(40f, 178f)
                horizontalLineToRelative(96f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(96f)
                arcTo(2f, 2f, 0f, false, false, 40f, 178f)
                close()
                moveToRelative(146f, -10f)
                verticalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(150f)
                verticalLineToRelative(82f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(91.1f)
                arcTo(50f, 50f, 0f, false, false, 186f, 168f)
                close()
                moveToRelative(32f, -74f)
                horizontalLineTo(197.84f)
                arcToRelative(14.71f, 14.71f, 0f, false, true, 0.16f, 2f)
                verticalLineToRelative(72f)
                arcToRelative(62.69f, 62.69f, 0f, false, true, -0.72f, 9.46f)
                arcTo(26f, 26f, 0f, false, false, 218f, 152f)
                close()
            }
        }.build()
        return _MicrosoftTeamsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftTeamsLogo: ImageVector? = null
