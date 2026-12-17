package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PeopleCommunity24: ImageVector
    get() {
        if (_PeopleCommunity24 != null) {
            return _PeopleCommunity24!!
        }
        _PeopleCommunity24 = ImageVector.Builder(
            name = "PeopleCommunity24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF3DCBFF), 1f to Color(0xFF14B1FF), center = Offset(11.3665f, 5.2848f), radius = 4.06f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 3f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, 6.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 12f, 3f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF008CE2), 1f to Color(0xFF0068C6), center = Offset(3.7369f, 6.8213f), radius = 4.9197f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF004695), center = Offset(18.0313f, 6.6839f), radius = 4.401f, tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF004695), center = Offset(15.6501f, 14.0808f), radius = 7.056f, tileMode = TileMode.Clamp),
            ) {
                moveTo(15.39f, 11.44f)
                curveToRelative(-0.93f, -0.25f, -1.9f, 0.3f, -2.14f, 1.24f)
                lineToRelative(-0.71f, 2.66f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 8.69f, 2.32f)
                lineToRelative(0.71f, -2.65f)
                curveToRelative(0.25f, -0.94f, -0.3f, -1.9f, -1.24f, -2.14f)
                lineToRelative(-5.31f, -1.43f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF008CE2), 1f to Color(0xFF0068C6), center = Offset(4.3585f, 11.8295f), radius = 10.478f, tileMode = TileMode.Clamp),
            ) {
                moveTo(8.6f, 11.44f)
                curveToRelative(0.94f, -0.25f, 1.9f, 0.3f, 2.15f, 1.24f)
                lineToRelative(0.71f, 2.66f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -8.69f, 2.32f)
                lineToRelative(-0.71f, -2.65f)
                curveToRelative(-0.25f, -0.94f, 0.3f, -1.9f, 1.24f, -2.14f)
                lineToRelative(5.3f, -1.43f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF3DCBFF), 1f to Color(0xFF14B1FF), center = Offset(11.1281f, 14.5142f), radius = 6.0953f, tileMode = TileMode.Clamp),
            ) {
                moveTo(9.25f, 11f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(3.75f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                verticalLineToRelative(-3.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _PeopleCommunity24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity24: ImageVector? = null
