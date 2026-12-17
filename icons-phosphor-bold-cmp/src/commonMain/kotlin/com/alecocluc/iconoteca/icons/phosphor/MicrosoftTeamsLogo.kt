package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MicrosoftTeamsLogo: ImageVector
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
                moveTo(116f, 104f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(116f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(32f)
                arcTo(12f, 12f, 0f, false, true, 116f, 104f)
                close()
                moveTo(240f, 92.74f)
                verticalLineTo(152f)
                arcTo(44f, 44f, 0f, false, true, 198f, 196f)
                arcTo(68f, 68f, 0f, false, true, 76f, 200f)
                horizontalLineTo(36f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(76f)
                arcTo(20f, 20f, 0f, false, true, 36f, 56f)
                horizontalLineTo(92f)
                arcToRelative(44f, 44f, 0f, false, true, 80.51f, -24.53f)
                arcTo(36f, 36f, 0f, false, true, 221.94f, 76f)
                horizontalLineToRelative(1.32f)
                arcTo(16.76f, 16.76f, 0f, false, true, 240f, 92.74f)
                close()
                moveTo(180f, 55.09f)
                curveToRelative(0f, 0.3f, 0f, 0.6f, 0f, 0.91f)
                arcToRelative(44.14f, 44.14f, 0f, false, true, -4.77f, 20f)
                horizontalLineTo(188f)
                arcToRelative(12f, 12f, 0f, true, false, -8f, -20.91f)
                close()
                moveTo(116f, 56f)
                horizontalLineToRelative(24f)
                arcToRelative(19.93f, 19.93f, 0f, false, true, 14.86f, 6.66f)
                arcTo(20.25f, 20.25f, 0f, false, false, 156f, 56f)
                arcToRelative(20f, 20f, 0f, false, false, -40f, 0f)
                close()
                moveTo(40f, 176f)
                horizontalLineToRelative(96f)
                verticalLineTo(80f)
                horizontalLineTo(40f)
                close()
                moveToRelative(140f, -8f)
                verticalLineTo(100f)
                horizontalLineTo(160f)
                verticalLineToRelative(80f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(105.86f)
                arcTo(44f, 44f, 0f, false, false, 180f, 168f)
                close()
                moveToRelative(36f, -68f)
                horizontalLineTo(204f)
                verticalLineToRelative(68f)
                curveToRelative(0f, 0.79f, 0f, 1.57f, -0.06f, 2.35f)
                arcTo(20f, 20f, 0f, false, false, 216f, 152f)
                close()
            }
        }.build()
        return _MicrosoftTeamsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftTeamsLogo: ImageVector? = null
