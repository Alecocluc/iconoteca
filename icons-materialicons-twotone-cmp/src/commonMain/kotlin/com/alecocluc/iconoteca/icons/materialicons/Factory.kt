package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Factory: ImageVector
    get() {
        if (_Factory != null) {
            return _Factory!!
        }
        _Factory = ImageVector.Builder(
            name = "Factory",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 12f)
                verticalLineTo(9.95f)
                lineToRelative(-5f, 2f)
                verticalLineTo(10f)
                lineToRelative(-3f, 1.32f)
                verticalLineTo(20f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(-3f, 6f)
                horizontalLineTo(7f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 22f)
                horizontalLineTo(2f)
                verticalLineTo(10f)
                lineToRelative(7f, -3f)
                verticalLineToRelative(2f)
                lineToRelative(5f, -2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                lineToRelative(1f, -8f)
                horizontalLineToRelative(3f)
                lineToRelative(1f, 8f)
                verticalLineToRelative(12f)
                close()
                moveTo(12f, 9.95f)
                lineToRelative(-5f, 2f)
                verticalLineTo(10f)
                lineToRelative(-3f, 1.32f)
                verticalLineTo(20f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-8f)
                verticalLineTo(9.95f)
                close()
                moveTo(11f, 18f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-4f, 0f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                horizontalLineTo(7f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(10f, -4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _Factory!!
    }

@Suppress("ObjectPropertyName")
private var _Factory: ImageVector? = null
