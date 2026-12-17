package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Sip: ImageVector
    get() {
        if (_Sip != null) {
            return _Sip!!
        }
        _Sip = ImageVector.Builder(
            name = "Sip",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 10.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-10f, 6.5f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(10f)
                verticalLineTo(15f)
                horizontalLineTo(5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(-0.75f)
                horizontalLineTo(5f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(3f, 4.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(9f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(6f, -6f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(14f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _Sip!!
    }

@Suppress("ObjectPropertyName")
private var _Sip: ImageVector? = null
