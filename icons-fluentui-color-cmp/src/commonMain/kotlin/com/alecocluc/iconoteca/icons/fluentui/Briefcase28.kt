package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Briefcase28: ImageVector
    get() {
        if (_Briefcase28 != null) {
            return _Briefcase28!!
        }
        _Briefcase28 = ImageVector.Builder(
            name = "Briefcase28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF163697), start = Offset(8.54f, 3.25f), end = Offset(11.18f, 11.2f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16.75f, 2.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(7f)
                lineToRelative(-5f, 3f)
                lineToRelative(-5f, -3f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(5.5f)
                close()
                moveTo(11.25f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(7f)
                verticalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-5.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(3.79f, 15.06f), end = Offset(9.73f, 35.32f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 13f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(7.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 24f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 20.25f)
                verticalLineTo(13f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF194694), 0.75f to Color(0x00367AF2), center = Offset(14f, 13f), radius = 11f, tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 13f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(7.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 24f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 20.25f)
                verticalLineTo(13f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF80F1E6), 0.55f to Color(0xFF40C4F5), 1f to Color(0xFF00A2FA), start = Offset(5.2f, 7.42f), end = Offset(16.26f, 19.72f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 10.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 7f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 10.75f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 17f, 3f, 16f, 3f, 14.75f)
                verticalLineToRelative(-4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB8F5FF), 0.84f to Color(0xFF7CECFF), start = Offset(13.99f, 13.52f), end = Offset(13.99f, 18.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.25f, 13.52f)
                horizontalLineToRelative(-2.51f)
                curveToRelative(-0.7f, 0f, -1.26f, 0.55f, -1.26f, 1.24f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.68f, 0.57f, 1.24f, 1.26f, 1.24f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.7f, 0f, 1.26f, -0.56f, 1.26f, -1.25f)
                verticalLineToRelative(-2.49f)
                curveToRelative(0f, -0.69f, -0.56f, -1.24f, -1.25f, -1.24f)
                close()
            }
        }.build()
        return _Briefcase28!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase28: ImageVector? = null
