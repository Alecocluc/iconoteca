package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Apmterminals: ImageVector
    get() {
        if (_Apmterminals != null) {
            return _Apmterminals!!
        }
        _Apmterminals = ImageVector.Builder(
            name = "Apmterminals",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.8f, 2.95f)
                lineTo(0f, 16.55f)
                verticalLineToRelative(4.5f)
                lineTo(24f, 9.32f)
                verticalLineTo(2.95f)
                close()
                moveToRelative(0.2f, 10.1f)
                lineToRelative(-8.87f, 4.21f)
                verticalLineToRelative(3.68f)
                lineToRelative(8.87f, -3.4f)
                close()
            }
        }.build()
        return _Apmterminals!!
    }

@Suppress("ObjectPropertyName")
private var _Apmterminals: ImageVector? = null
