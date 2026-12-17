package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentProhibited24: ImageVector
    get() {
        if (_DocumentProhibited24 != null) {
            return _DocumentProhibited24!!
        }
        _DocumentProhibited24 = ImageVector.Builder(
            name = "DocumentProhibited24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-6.81f)
                arcTo(6.5f, 6.5f, 0f, false, false, 4f, 11.5f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(1.5f, 0.5f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5.5f)
                lineToRelative(-6f, -6f)
                close()
                moveToRelative(-1.5f, 15f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-9.5f, 0f)
                curveToRelative(0f, 0.83f, 0.25f, 1.6f, 0.7f, 2.25f)
                lineToRelative(5.55f, -5.56f)
                arcToRelative(4f, 4f, 0f, false, false, -6.25f, 3.3f)
                close()
                moveToRelative(4f, 4f)
                arcToRelative(4f, 4f, 0f, false, false, 3.3f, -6.25f)
                lineToRelative(-5.55f, 5.56f)
                curveToRelative(0.64f, 0.44f, 1.42f, 0.69f, 2.25f, 0.69f)
                close()
            }
        }.build()
        return _DocumentProhibited24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentProhibited24: ImageVector? = null
