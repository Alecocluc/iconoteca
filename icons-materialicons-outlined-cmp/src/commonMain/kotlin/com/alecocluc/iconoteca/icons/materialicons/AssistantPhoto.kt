package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AssistantPhoto: ImageVector
    get() {
        if (_AssistantPhoto != null) {
            return _AssistantPhoto!!
        }
        _AssistantPhoto = ImageVector.Builder(
            name = "AssistantPhoto",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.36f, 6f)
                lineToRelative(0.08f, 0.39f)
                lineToRelative(0.32f, 1.61f)
                horizontalLineTo(18f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-3.36f)
                lineToRelative(-0.08f, -0.39f)
                lineToRelative(-0.32f, -1.61f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(5.36f)
                moveTo(14f, 4f)
                horizontalLineTo(5f)
                verticalLineToRelative(17f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(5.6f)
                lineToRelative(0.4f, 2f)
                horizontalLineToRelative(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(-5.6f)
                lineTo(14f, 4f)
                close()
            }
        }.build()
        return _AssistantPhoto!!
    }

@Suppress("ObjectPropertyName")
private var _AssistantPhoto: ImageVector? = null
