package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PeopleCommunity16: ImageVector
    get() {
        if (_PeopleCommunity16 != null) {
            return _PeopleCommunity16!!
        }
        _PeopleCommunity16 = ImageVector.Builder(
            name = "PeopleCommunity16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF004695), center = Offset(10.8121f, 9.4465f), radius = 4.6491f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10.99f, 7.71f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.84f, 1.06f)
                lineToRelative(-0.39f, 1.45f)
                arcToRelative(3f, 3f, 0f, true, false, 5.8f, 1.56f)
                lineToRelative(0.39f, -1.45f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.06f, -1.84f)
                lineToRelative(-2.9f, -0.78f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF008CE2), 1f to Color(0xFF0068C6), center = Offset(2.55f, 7.96f), radius = 6.9038f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5.01f, 7.71f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.84f, 1.06f)
                lineToRelative(0.39f, 1.45f)
                arcToRelative(3f, 3f, 0f, true, true, -5.8f, 1.56f)
                lineToRelative(-0.39f, -1.45f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.06f, -1.84f)
                lineToRelative(2.9f, -0.78f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF3DCBFF), 1f to Color(0xFF14B1FF), center = Offset(7.4218f, 9.4522f), radius = 4.2242f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6.5f, 7f)
                curveTo(5.67f, 7f, 5f, 7.67f, 5f, 8.5f)
                verticalLineTo(11f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF3DCBFF), 1f to Color(0xFF14B1FF), center = Offset(7.5203f, 2.756f), radius = 3.1231f, tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 1f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF008CE2), 1f to Color(0xFF0068C6), center = Offset(2.1547f, 4.2111f), radius = 3.2798f, tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 3f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF004695), center = Offset(12.3585f, 4.1252f), radius = 2.934f, tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 3f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
        }.build()
        return _PeopleCommunity16!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity16: ImageVector? = null
