package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PeopleCommunity32: ImageVector
    get() {
        if (_PeopleCommunity32 != null) {
            return _PeopleCommunity32!!
        }
        _PeopleCommunity32 = ImageVector.Builder(
            name = "PeopleCommunity32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF3DCBFF), 1f to Color(0xFF14B1FF), center = Offset(15.1274f, 6.1616f), radius = 5.6215f, tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 3f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF008CE2), 1f to Color(0xFF0068C6), center = Offset(4.3094f, 8.4223f), radius = 6.5596f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 6f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF004695), center = Offset(24.717f, 8.2504f), radius = 5.8681f, tileMode = TileMode.Clamp),
            ) {
                moveTo(26f, 6f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF004695), center = Offset(21.5423f, 18.7927f), radius = 9.3806f, tileMode = TileMode.Clamp),
            ) {
                moveTo(21.38f, 15.3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.06f, 1.76f)
                lineToRelative(-0.9f, 3.38f)
                arcTo(6f, 6f, 0f, false, false, 29f, 23.55f)
                lineToRelative(0.9f, -3.38f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.77f, -3.06f)
                lineToRelative(-6.76f, -1.81f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF008CE2), 1f to Color(0xFF0068C6), center = Offset(5.1345f, 15.8138f), radius = 13.9298f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10.61f, 15.3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.07f, 1.76f)
                lineToRelative(0.9f, 3.38f)
                arcTo(6f, 6f, 0f, true, true, 3f, 23.55f)
                lineToRelative(-0.9f, -3.38f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.76f, -3.06f)
                lineToRelative(6.76f, -1.81f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF3DCBFF), 1f to Color(0xFF14B1FF), center = Offset(14.847f, 18.9188f), radius = 8.4483f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12.5f, 14f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineTo(22f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineToRelative(-5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _PeopleCommunity32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity32: ImageVector? = null
