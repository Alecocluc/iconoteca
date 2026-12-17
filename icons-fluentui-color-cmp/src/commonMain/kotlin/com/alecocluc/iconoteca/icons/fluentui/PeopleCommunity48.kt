package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PeopleCommunity48: ImageVector
    get() {
        if (_PeopleCommunity48 != null) {
            return _PeopleCommunity48!!
        }
        _PeopleCommunity48 = ImageVector.Builder(
            name = "PeopleCommunity48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF3DCBFF), 1f to Color(0xFF14B1FF), center = Offset(22.748f, 9.5636f), radius = 8.1199f, tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 5f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, 13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, -13f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF008CE2), 1f to Color(0xFF0068C6), center = Offset(7.1864f, 12.3347f), radius = 9.0194f, tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 9f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF004695), center = Offset(36.7402f, 12.0835f), radius = 8.0686f, tileMode = TileMode.Clamp),
            ) {
                moveTo(38.5f, 9f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF004695), center = Offset(31.2525f, 27.1196f), radius = 14.1533f, tileMode = TileMode.Clamp),
            ) {
                moveTo(30.48f, 21.82f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.98f, 2.3f)
                lineTo(25f, 29.67f)
                arcToRelative(9f, 9f, 0f, true, false, 17.4f, 4.66f)
                lineToRelative(1.48f, -5.56f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -2.3f, -3.98f)
                lineToRelative(-11.1f, -2.97f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF008CE2), 1f to Color(0xFF0068C6), center = Offset(8.7265f, 22.6031f), radius = 21.017f, tileMode = TileMode.Clamp),
            ) {
                moveTo(17.52f, 21.82f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.98f, 2.3f)
                lineTo(23f, 29.67f)
                arcTo(9f, 9f, 0f, true, true, 5.6f, 34.33f)
                lineToRelative(-1.48f, -5.56f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.3f, -3.98f)
                lineToRelative(11.1f, -2.97f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF3DCBFF), 1f to Color(0xFF14B1FF), center = Offset(22.27f, 28.02f), radius = 12.1907f, tileMode = TileMode.Clamp),
            ) {
                moveTo(18.25f, 21f)
                arcTo(3.25f, 3.25f, 0f, false, false, 15f, 24.25f)
                verticalLineTo(32f)
                arcToRelative(9f, 9f, 0f, true, false, 18f, 0f)
                verticalLineToRelative(-7.75f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-11.5f)
                close()
            }
        }.build()
        return _PeopleCommunity48!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity48: ImageVector? = null
