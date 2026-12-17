package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Chalet: ImageVector
    get() {
        if (_Chalet != null) {
            return _Chalet!!
        }
        _Chalet = ImageVector.Builder(
            name = "Chalet",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(13f, 18f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-3f)
                horizontalLineTo(9f)
                verticalLineToRelative(3f)
                horizontalLineTo(7f)
                verticalLineToRelative(-4.67f)
                lineToRelative(3f, -3f)
                lineToRelative(3f, 3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 15f)
                lineTo(10f, 7.5f)
                lineTo(2.5f, 15f)
                lineToRelative(1.41f, 1.41f)
                lineTo(5f, 15.33f)
                verticalLineTo(20f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-4.67f)
                lineToRelative(1.09f, 1.09f)
                lineTo(17.5f, 15f)
                close()
                moveTo(13f, 18f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-3f)
                horizontalLineTo(9f)
                verticalLineToRelative(3f)
                horizontalLineTo(7f)
                verticalLineToRelative(-4.67f)
                lineToRelative(3f, -3f)
                lineToRelative(3f, 3f)
                verticalLineTo(18f)
                close()
                moveToRelative(9f, -10.5f)
                horizontalLineToRelative(-1.19f)
                lineToRelative(0.75f, 0.75f)
                lineToRelative(-0.71f, 0.71f)
                lineToRelative(-1.46f, -1.46f)
                horizontalLineToRelative(-0.89f)
                verticalLineToRelative(0.89f)
                lineToRelative(1.45f, 1.45f)
                lineToRelative(-0.71f, 0.71f)
                lineToRelative(-0.74f, -0.74f)
                verticalLineTo(11f)
                horizontalLineToRelative(-1f)
                verticalLineTo(9.81f)
                lineToRelative(-0.75f, 0.75f)
                lineToRelative(-0.71f, -0.71f)
                lineToRelative(1.45f, -1.45f)
                verticalLineToRelative(-0.9f)
                horizontalLineToRelative(-0.89f)
                lineToRelative(-1.45f, 1.45f)
                lineToRelative(-0.71f, -0.71f)
                lineToRelative(0.75f, -0.75f)
                horizontalLineTo(14f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1.19f)
                lineToRelative(-0.75f, -0.75f)
                lineToRelative(0.71f, -0.71f)
                lineToRelative(1.45f, 1.45f)
                horizontalLineToRelative(0.89f)
                verticalLineToRelative(-0.87f)
                lineToRelative(-1.45f, -1.45f)
                lineToRelative(0.71f, -0.71f)
                lineToRelative(0.75f, 0.75f)
                verticalLineTo(3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1.19f)
                lineToRelative(0.75f, -0.75f)
                lineToRelative(0.71f, 0.71f)
                lineToRelative(-1.46f, 1.46f)
                verticalLineToRelative(0.89f)
                horizontalLineToRelative(0.89f)
                lineToRelative(1.45f, -1.45f)
                lineToRelative(0.71f, 0.71f)
                lineToRelative(-0.74f, 0.74f)
                horizontalLineTo(22f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _Chalet!!
    }

@Suppress("ObjectPropertyName")
private var _Chalet: ImageVector? = null
