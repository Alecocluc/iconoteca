package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Rsvp: ImageVector
    get() {
        if (_Rsvp != null) {
            return _Rsvp!!
        }
        _Rsvp = ImageVector.Builder(
            name = "Rsvp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 9f)
                horizontalLineToRelative(1.5f)
                lineToRelative(-1.75f, 6f)
                horizontalLineToRelative(-1.5f)
                lineTo(12.5f, 9f)
                horizontalLineTo(14f)
                lineToRelative(1f, 3.43f)
                lineTo(16f, 9f)
                close()
                moveTo(5.1f, 12.9f)
                lineTo(6f, 15f)
                horizontalLineTo(4.5f)
                lineToRelative(-0.85f, -2f)
                horizontalLineTo(2.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(1f)
                verticalLineTo(9f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.85f, 0f, 1.5f, 0.65f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.6f, -0.4f, 1.15f, -0.9f, 1.4f)
                close()
                moveToRelative(-0.6f, -2.4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(17f, 2.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineTo(18f)
                verticalLineTo(9f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveToRelative(0f, -2.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                close()
                moveTo(11.5f, 9f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineTo(14f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-0.75f)
                horizontalLineTo(7.75f)
                curveToRelative(-0.41f, 0f, -0.75f, -0.34f, -0.75f, -0.75f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(3.5f)
                close()
            }
        }.build()
        return _Rsvp!!
    }

@Suppress("ObjectPropertyName")
private var _Rsvp: ImageVector? = null
