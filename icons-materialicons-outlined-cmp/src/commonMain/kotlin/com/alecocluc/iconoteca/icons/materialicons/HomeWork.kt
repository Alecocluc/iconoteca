package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.HomeWork: ImageVector
    get() {
        if (_HomeWork != null) {
            return _HomeWork!!
        }
        _HomeWork = ImageVector.Builder(
            name = "HomeWork",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 11f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                verticalLineTo(11f)
                lineTo(8f, 6f)
                lineToRelative(-7f, 5f)
                close()
                moveToRelative(12f, 8f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-5f)
                horizontalLineTo(5f)
                verticalLineToRelative(5f)
                horizontalLineTo(3f)
                verticalLineToRelative(-6.97f)
                lineToRelative(5f, -3.57f)
                lineToRelative(5f, 3.57f)
                verticalLineTo(19f)
                close()
                moveToRelative(4f, -12f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                verticalLineToRelative(1.97f)
                lineToRelative(2f, 1.43f)
                verticalLineTo(5f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                verticalLineTo(3f)
                close()
            }
        }.build()
        return _HomeWork!!
    }

@Suppress("ObjectPropertyName")
private var _HomeWork: ImageVector? = null
