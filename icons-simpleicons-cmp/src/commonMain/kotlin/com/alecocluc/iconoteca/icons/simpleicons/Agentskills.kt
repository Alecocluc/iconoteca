package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Agentskills: ImageVector
    get() {
        if (_Agentskills != null) {
            return _Agentskills!!
        }
        _Agentskills = ImageVector.Builder(
            name = "Agentskills",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 0f)
                lineToRelative(10.392f, 6f)
                verticalLineToRelative(12f)
                lineTo(12f, 24f)
                lineTo(1.608f, 18f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _Agentskills!!
    }

@Suppress("ObjectPropertyName")
private var _Agentskills: ImageVector? = null
