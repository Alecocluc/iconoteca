package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Jira: ImageVector
    get() {
        if (_Jira != null) {
            return _Jira!!
        }
        _Jira = ImageVector.Builder(
            name = "Jira",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(498.5f, 241.7f)
                curveToRelative(-72.9f, -72.7f, -169.4f, -169.9f, -241.5f, -241.7f)
                curveToRelative(-165.5f, 164.9f, -242.5f, 241.7f, -242.5f, 241.7f)
                curveToRelative(-7.9f, 7.9f, -7.9f, 20.7f, 0f, 28.7f)
                curveToRelative(132.8f, 132.3f, 61.8f, 61.5f, 242.5f, 241.6f)
                curveToRelative(379.4f, -378f, 15.7f, -16.7f, 241.5f, -241.7f)
                curveToRelative(8f, -7.9f, 8f, -20.7f, 0f, -28.6f)
                close()
                moveTo(257f, 331.7f)
                lineToRelative(-76f, -75.7f)
                lineToRelative(76f, -75.7f)
                lineToRelative(76f, 75.7f)
                lineToRelative(-76f, 75.7f)
                close()
            }
        }.build()
        return _Jira!!
    }

@Suppress("ObjectPropertyName")
private var _Jira: ImageVector? = null
