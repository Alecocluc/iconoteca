package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PeopleCommunity20: ImageVector
    get() {
        if (_PeopleCommunity20 != null) {
            return _PeopleCommunity20!!
        }
        _PeopleCommunity20 = ImageVector.Builder(
            name = "PeopleCommunity20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF004695), center = Offset(13.3471f, 11.8425f), radius = 6.2812f, tileMode = TileMode.Clamp),
            ) {
                moveTo(13.06f, 9.49f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.84f, 1.06f)
                lineToRelative(-0.64f, 2.42f)
                arcToRelative(4f, 4f, 0f, false, false, 7.73f, 2.07f)
                lineToRelative(0.64f, -2.42f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.06f, -1.84f)
                lineTo(13.06f, 9.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF008CE2), 1f to Color(0xFF0068C6), center = Offset(3.0977f, 9.8475f), radius = 9.3273f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6.94f, 9.49f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.84f, 1.06f)
                lineToRelative(0.65f, 2.42f)
                arcToRelative(4f, 4f, 0f, true, true, -7.73f, 2.07f)
                lineToRelative(-0.65f, -2.42f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.06f, -1.84f)
                lineTo(6.94f, 9.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF3DCBFF), 1f to Color(0xFF14B1FF), center = Offset(9.4183f, 4.104f), radius = 3.7477f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 2f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF004695), center = Offset(15.6958f, 5.4052f), radius = 3.6675f, tileMode = TileMode.Clamp),
            ) {
                moveTo(16.5f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF008CE2), 1f to Color(0xFF0068C6), center = Offset(2.4454f, 5.5116f), radius = 4.0997f, tileMode = TileMode.Clamp),
            ) {
                moveTo(3.5f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF3DCBFF), 1f to Color(0xFF14B1FF), center = Offset(9.2263f, 12.1559f), radius = 5.4714f, tileMode = TileMode.Clamp),
            ) {
                moveTo(7.5f, 9f)
                curveTo(6.67f, 9f, 6f, 9.67f, 6f, 10.5f)
                verticalLineTo(14f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _PeopleCommunity20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity20: ImageVector? = null
