package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MicrosoftTeamsLogo: ImageVector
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
                moveTo(108f, 104f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(92f)
                verticalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(108f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, true, 108f, 104f)
                close()
                moveTo(228f, 92.74f)
                verticalLineTo(152f)
                arcToRelative(36f, 36f, 0f, false, true, -35.44f, 36f)
                arcToRelative(60f, 60f, 0f, false, true, -113.13f, 0f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 40f, 68f)
                horizontalLineToRelative(62.07f)
                arcToRelative(36f, 36f, 0f, false, true, 66.48f, -27.36f)
                arcToRelative(28f, 28f, 0f, false, true, 35f, 43.36f)
                horizontalLineToRelative(15.69f)
                arcTo(8.75f, 8.75f, 0f, false, true, 228f, 92.74f)
                close()
                moveTo(171.23f, 48.61f)
                arcTo(36f, 36f, 0f, false, true, 158.64f, 84f)
                horizontalLineTo(184f)
                arcToRelative(20f, 20f, 0f, true, false, -12.77f, -35.39f)
                close()
                moveTo(110.71f, 68f)
                horizontalLineTo(136f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(1.29f)
                arcTo(28f, 28f, 0f, true, false, 110.71f, 68f)
                close()
                moveTo(40f, 180f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(96f)
                arcTo(4f, 4f, 0f, false, false, 40f, 180f)
                close()
                moveToRelative(148f, -12f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(148f)
                verticalLineToRelative(84f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(88f)
                arcToRelative(52f, 52f, 0f, false, false, 100f, -20f)
                close()
                moveToRelative(32f, -75.26f)
                arcToRelative(0.74f, 0.74f, 0f, false, false, -0.74f, -0.74f)
                horizontalLineToRelative(-24f)
                arcToRelative(11.8f, 11.8f, 0f, false, true, 0.7f, 4f)
                verticalLineToRelative(72f)
                arcToRelative(60.23f, 60.23f, 0f, false, true, -1.18f, 11.86f)
                arcTo(28f, 28f, 0f, false, false, 220f, 152f)
                close()
            }
        }.build()
        return _MicrosoftTeamsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftTeamsLogo: ImageVector? = null
