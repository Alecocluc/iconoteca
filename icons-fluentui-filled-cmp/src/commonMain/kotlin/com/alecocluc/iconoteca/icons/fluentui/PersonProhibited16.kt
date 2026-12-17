package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonProhibited16: ImageVector
    get() {
        if (_PersonProhibited16 != null) {
            return _PersonProhibited16!!
        }
        _PersonProhibited16 = ImageVector.Builder(
            name = "PersonProhibited16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 15f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
                moveToRelative(-2.8f, -2.4f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -4.9f, 4.9f)
                close()
                moveToRelative(0.7f, 0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.9f, -4.9f)
                lineToRelative(-4.9f, 4.9f)
                close()
                moveToRelative(1.23f, -8.23f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -3.3f, 1.85f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 3.3f, -1.85f)
                close()
                moveTo(5.6f, 8f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 0.62f, 5.96f)
                curveTo(3.55f, 13.66f, 2f, 11.8f, 2f, 10f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(2.1f)
                close()
            }
        }.build()
        return _PersonProhibited16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonProhibited16: ImageVector? = null
