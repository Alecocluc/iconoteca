package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Html: ImageVector
    get() {
        if (_Html != null) {
            return _Html!!
        }
        _Html = ImageVector.Builder(
            name = "Html",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 9f)
                horizontalLineTo(5f)
                verticalLineToRelative(6f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(15f)
                horizontalLineTo(0f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                close()
                moveToRelative(14f, 0f)
                horizontalLineTo(13f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-4.5f)
                horizontalLineToRelative(1f)
                verticalLineTo(14f)
                horizontalLineTo(16f)
                verticalLineToRelative(-3.51f)
                horizontalLineToRelative(1f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveTo(11f, 9f)
                horizontalLineTo(6f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.75f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-4.5f)
                horizontalLineTo(11f)
                verticalLineTo(9f)
                close()
                moveToRelative(13f, 6f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(9f)
                horizontalLineTo(20f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _Html!!
    }

@Suppress("ObjectPropertyName")
private var _Html: ImageVector? = null
