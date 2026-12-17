package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Clickhouse: ImageVector
    get() {
        if (_Clickhouse != null) {
            return _Clickhouse!!
        }
        _Clickhouse = ImageVector.Builder(
            name = "Clickhouse",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.333f, 10f)
                horizontalLineTo(24f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2.667f)
                close()
                moveTo(16f, 1.335f)
                horizontalLineToRelative(2.667f)
                verticalLineToRelative(21.33f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-5.333f, 0f)
                horizontalLineToRelative(2.666f)
                verticalLineToRelative(21.33f)
                horizontalLineToRelative(-2.666f)
                close()
                moveTo(0f, 22.665f)
                verticalLineTo(1.335f)
                horizontalLineToRelative(2.667f)
                verticalLineToRelative(21.33f)
                close()
                moveToRelative(5.333f, -21.33f)
                horizontalLineTo(8f)
                verticalLineToRelative(21.33f)
                horizontalLineTo(5.333f)
                close()
            }
        }.build()
        return _Clickhouse!!
    }

@Suppress("ObjectPropertyName")
private var _Clickhouse: ImageVector? = null
