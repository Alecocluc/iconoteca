package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Langchain: ImageVector
    get() {
        if (_Langchain != null) {
            return _Langchain!!
        }
        _Langchain = ImageVector.Builder(
            name = "Langchain",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.796f, 0f)
                arcToRelative(6.93f, 6.93f, 0f, false, false, -4.91f, 2.019f)
                lineTo(5.451f, 5.455f)
                lineToRelative(3.273f, 3.27f)
                lineToRelative(3.432f, -3.432f)
                arcToRelative(2.284f, 2.284f, 0f, false, true, 3.277f, 0f)
                arcToRelative(2.28f, 2.28f, 0f, false, true, 0f, 3.275f)
                lineTo(12f, 12.001f)
                lineToRelative(3.273f, 3.273f)
                lineToRelative(3.433f, -3.435f)
                curveToRelative(2.692f, -2.692f, 2.692f, -7.127f, 0f, -9.82f)
                arcTo(6.92f, 6.92f, 0f, false, false, 13.796f, 0f)
                moveToRelative(-5.07f, 8.728f)
                lineToRelative(-3.433f, 3.434f)
                curveToRelative(-2.692f, 2.693f, -2.692f, 7.126f, 0f, 9.819f)
                arcTo(6.92f, 6.92f, 0f, false, false, 10.203f, 24f)
                arcToRelative(6.93f, 6.93f, 0f, false, false, 4.911f, -2.02f)
                lineToRelative(3.432f, -3.432f)
                lineToRelative(-3.271f, -3.272f)
                lineToRelative(-3.433f, 3.433f)
                arcToRelative(2.284f, 2.284f, 0f, false, true, -3.277f, 0f)
                arcToRelative(2.28f, 2.28f, 0f, false, true, 0f, -3.276f)
                lineTo(12f, 12f)
                close()
            }
        }.build()
        return _Langchain!!
    }

@Suppress("ObjectPropertyName")
private var _Langchain: ImageVector? = null
