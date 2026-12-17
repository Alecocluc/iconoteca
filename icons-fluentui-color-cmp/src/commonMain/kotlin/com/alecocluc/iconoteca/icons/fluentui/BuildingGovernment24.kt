package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.BuildingGovernment24: ImageVector
    get() {
        if (_BuildingGovernment24 != null) {
            return _BuildingGovernment24!!
        }
        _BuildingGovernment24 = ImageVector.Builder(
            name = "BuildingGovernment24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF70777D)),
            ) {
                moveTo(11f, 4.5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(11f)
                verticalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFF83F54)),
            ) {
                moveTo(11f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC205), 0.73f to Color(0xFFFFA43D), 1f to Color(0xFFE67505), start = Offset(12f, 6f), end = Offset(12f, 13.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 13f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(5f)
                verticalLineTo(13f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFD638), 1f to Color(0x00FFD638), center = Offset(16.9f, 7.15f), radius = 4.0385f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 13f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(5f)
                verticalLineTo(13f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFAAB3BD), 1f to Color(0xFF889096), start = Offset(9.81f, 13f), end = Offset(19.14f, 22.54f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 15.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 13f)
                horizontalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(5.75f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(15.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFB357), 1f to Color(0x00FFB357), center = Offset(20.7528f, 12.9969f), radius = 5.1807f, tileMode = TileMode.Clamp),
                fillAlpha = 0.6f,
            ) {
                moveTo(2f, 15.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 13f)
                horizontalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(5.75f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(15.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF55595E)),
            ) {
                moveTo(9.5f, 17.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(22f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-4.25f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF63686E)),
            ) {
                moveTo(5.75f, 15.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(13.25f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFCA6407)),
            ) {
                moveTo(16f, 9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.5f)
                close()
                moveTo(12f, 9f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(-2.5f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _BuildingGovernment24!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingGovernment24: ImageVector? = null
