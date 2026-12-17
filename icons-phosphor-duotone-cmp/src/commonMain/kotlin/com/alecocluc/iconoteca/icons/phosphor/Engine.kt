package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Engine: ImageVector
    get() {
        if (_Engine != null) {
            return _Engine!!
        }
        _Engine = ImageVector.Builder(
            name = "Engine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 120f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(195.31f)
                arcToRelative(8f, 8f, 0f, false, false, -5.65f, 2.34f)
                lineToRelative(-35.32f, 35.32f)
                arcToRelative(8f, 8f, 0f, false, true, -5.65f, 2.34f)
                horizontalLineTo(83.31f)
                arcToRelative(8f, 8f, 0f, false, true, -5.65f, -2.34f)
                lineTo(42.34f, 178.34f)
                arcTo(8f, 8f, 0f, false, true, 40f, 172.69f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(148.69f)
                arcToRelative(8f, 8f, 0f, false, true, 5.65f, 2.34f)
                lineToRelative(35.32f, 35.32f)
                arcToRelative(8f, 8f, 0f, false, false, 5.65f, 2.34f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 120f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 104f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(24f)
                horizontalLineTo(224f)
                verticalLineTo(120f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(195.31f)
                lineTo(160f, 68.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 148.69f, 64f)
                horizontalLineTo(128f)
                verticalLineTo(48f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(24f)
                verticalLineTo(64f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 80f)
                verticalLineToRelative(56f)
                horizontalLineTo(16f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(152f)
                horizontalLineTo(32f)
                verticalLineToRelative(20.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 36.69f, 184f)
                lineTo(72f, 219.31f)
                arcTo(15.86f, 15.86f, 0f, false, false, 83.31f, 224f)
                horizontalLineToRelative(65.38f)
                arcTo(15.86f, 15.86f, 0f, false, false, 160f, 219.31f)
                lineTo(195.31f, 184f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(152f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(112f)
                arcTo(8f, 8f, 0f, false, false, 248f, 104f)
                close()
                moveToRelative(-40f, 64f)
                horizontalLineTo(195.31f)
                arcTo(15.86f, 15.86f, 0f, false, false, 184f, 172.69f)
                lineTo(148.69f, 208f)
                horizontalLineTo(83.31f)
                lineTo(48f, 172.69f)
                verticalLineTo(80f)
                horizontalLineTo(148.69f)
                lineTo(184f, 115.31f)
                arcTo(15.86f, 15.86f, 0f, false, false, 195.31f, 120f)
                horizontalLineTo(208f)
                close()
            }
        }.build()
        return _Engine!!
    }

@Suppress("ObjectPropertyName")
private var _Engine: ImageVector? = null
