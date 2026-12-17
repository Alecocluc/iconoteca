package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PeopleCommunity28: ImageVector
    get() {
        if (_PeopleCommunity28 != null) {
            return _PeopleCommunity28!!
        }
        _PeopleCommunity28 = ImageVector.Builder(
            name = "PeopleCommunity28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFF008CE2), 1f to Color(0xFF0068C6), center = Offset(4.0276f, 8.1218f), radius = 5.7396f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5.5f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF004695), center = Offset(21.3686f, 7.964f), radius = 5.1346f, tileMode = TileMode.Clamp),
            ) {
                moveTo(22.5f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF3DCBFF), 1f to Color(0xFF14B1FF), center = Offset(13.233f, 5.8074f), radius = 4.9969f, tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 3f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF004695), center = Offset(18.9222f, 17.2801f), radius = 7.8721f, tileMode = TileMode.Clamp),
            ) {
                moveTo(18.43f, 14.33f)
                curveToRelative(-0.94f, -0.25f, -1.9f, 0.3f, -2.15f, 1.24f)
                lineToRelative(-0.84f, 3.14f)
                arcToRelative(5f, 5f, 0f, false, false, 9.66f, 2.59f)
                lineToRelative(0.84f, -3.14f)
                curveToRelative(0.25f, -0.94f, -0.3f, -1.9f, -1.23f, -2.15f)
                lineToRelative(-6.28f, -1.68f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF008CE2), 1f to Color(0xFF0068C6), center = Offset(4.6282f, 14.7722f), radius = 11.6897f, tileMode = TileMode.Clamp),
            ) {
                moveTo(9.58f, 14.33f)
                curveToRelative(0.93f, -0.25f, 1.89f, 0.3f, 2.14f, 1.24f)
                lineToRelative(0.84f, 3.14f)
                arcTo(5f, 5f, 0f, false, true, 2.9f, 21.3f)
                lineToRelative(-0.84f, -3.14f)
                curveToRelative(-0.25f, -0.94f, 0.3f, -1.9f, 1.24f, -2.15f)
                lineToRelative(6.28f, -1.68f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF3DCBFF), 1f to Color(0xFF14B1FF), center = Offset(13.04f, 17.21f), radius = 7.2021f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10.75f, 13f)
                curveTo(9.78f, 13f, 9f, 13.78f, 9f, 14.75f)
                verticalLineTo(20f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                verticalLineToRelative(-5.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _PeopleCommunity28!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity28: ImageVector? = null
